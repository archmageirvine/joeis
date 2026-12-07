package irvine.oeis;

import irvine.math.z.Z;
import irvine.oeis.a134.A134027;
import irvine.oeis.a134.A134028;
import irvine.oeis.a234.A234746;
import irvine.oeis.a234.A234751;
import irvine.oeis.a245.A245606;
import irvine.oeis.a245.A245705;
import irvine.oeis.a245.A245706;
import irvine.oeis.a245.A245812;
import irvine.oeis.a246.A246211;
import junit.framework.TestCase;

/**
 * Check inverse, involution, and rank restrictions of the permutations.
 * @author Gregory Morse
 */
public class PermutationFollowupsTest extends TestCase {

  public void testPrimeShifts() {
    for (final boolean full : new boolean[] {false, true}) {
      final PrimeShiftPermutation forward = new PrimeShiftPermutation(true, full);
      final PrimeShiftPermutation inverse = new PrimeShiftPermutation(false, full);
      for (int n = 1; n <= 256; ++n) {
        final Z value = Z.valueOf(n);
        assertEquals(value, inverse.a(forward.a(value)));
        assertEquals(value, forward.a(inverse.a(value)));
      }
    }
  }

  public void testParityBisections() {
    final DirectSequence forward = new A245705();
    final DirectSequence inverse = new A245706();
    for (int n = 1; n <= 64; ++n) {
      final Z value = Z.valueOf(n);
      assertEquals(value, inverse.a(forward.a(value)));
      assertEquals(value, forward.a(inverse.a(value)));
    }
  }

  public void testInvolutions() {
    for (final DirectSequence seq : new DirectSequence[] {
          new A245812(), new A246211(),
          DirectSequence.create(new A234746()), DirectSequence.create(new A234751())}) {
      for (int n = 1; n <= 128; ++n) {
        assertEquals(Z.valueOf(n), seq.a(seq.a(n)));
      }
    }
  }

  public void testPalindromes() {
    final A134027 palindromes = new A134027();
    final A134028 reverse = new A134028();
    for (int n = 0; n < 4096; ++n) {
      final Z value = Z.valueOf(n);
      if (value.equals(reverse.next())) {
        assertEquals(value, palindromes.next());
      }
    }
    assertTrue(palindromes.next().compareTo(Z.valueOf(4096)) >= 0);
  }

  public void testFixedPointCharacterization() {
    final A245606 permutation = new A245606();
    final A245705 composition = new A245705();
    Z previous = Z.ZERO;
    for (int n = 1; n <= 256; ++n) {
      final Z term = permutation.next();
      assertEquals(term.equals(previous.add(1)), composition.next().equals(Z.valueOf(n)));
      previous = term;
    }
  }
}
