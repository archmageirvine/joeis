package irvine.oeis;

import java.util.function.Predicate;

import irvine.factor.factor.FermiDirac;
import irvine.oeis.a000.A000027;

/**
 * Filter strict partitions in Fermi-Dirac-Heinz order.
 * @author Gregory Morse
 */
public class FermiDiracHeinzSequence extends FilterSequence {

  /**
   * Construct the sequence.
   * @param accept predicate on the parts in increasing order
   */
  protected FermiDiracHeinzSequence(final Predicate<int[]> accept) {
    super(1, new A000027(), n -> accept.test(FermiDirac.factors(n).stream().mapToInt(p -> Math.toIntExact(FermiDirac.count(p))).toArray()));
  }
}
