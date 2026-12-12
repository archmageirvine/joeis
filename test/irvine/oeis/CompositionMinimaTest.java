package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a333.A333629;
import irvine.oeis.a351.A351015;
import irvine.oeis.a397.A397890;
import junit.framework.TestCase;

/**
 * Direct enumeration checks of both minimum-rank searches.
 * @author Gregory Morse
 */
public class CompositionMinimaTest extends TestCase {

  public void testResistanceMinima() {
    final Z[] first = new Z[8];
    for (int j = 1; j <= 16384; ++j) {
      final Z rank = Z.valueOf(j);
      final int n = CompositionParts.resistance(CompositionRankFilter.composition(rank));
      if (n < first.length && first[n] == null) {
        first[n] = rank;
      }
    }
    final A333629 seq = new A333629();
    for (final Z rank : first) {
      assertEquals(rank, seq.next());
    }
  }

  public void testDistinctRunMinima() {
    final Z[] first = new Z[7];
    for (int j = 0; j <= 32768; ++j) {
      final Z rank = Z.valueOf(j);
      final int n = CompositionParts.distinctRuns(CompositionRankFilter.composition(rank));
      if (n < first.length && first[n] == null) {
        first[n] = rank;
      }
    }
    final A351015 seq = new A351015();
    for (final Z rank : first) {
      assertEquals(rank, seq.next());
    }
  }

  public void testDistinctRunCertificates() {
    final A351015 seq = new A351015();
    final A397890 lengths = new A397890();
    for (int n = 0; n <= 56; ++n) {
      final Z rank = seq.next();
      assertEquals(lengths.next(), Z.valueOf(rank.bitLength()));
      assertEquals(n, CompositionParts.distinctRuns(CompositionRankFilter.composition(rank)));
    }
  }
}
