package irvine.oeis.a328;

import irvine.math.function.Functions;
import irvine.oeis.FilterSequence;
import irvine.oeis.a000.A000027;

/**
 * A328359 Numbers k such that Omega(k - 2) = Omega(k) = Omega(k + 2) where Omega = A001222.
 * @author Gregory Morse
 */
public class A328359 extends FilterSequence {

  /** Construct the sequence. */
  public A328359() {
    super(1, new A000027().skip(2), k -> {
      final int omega = Functions.BIG_OMEGA.i(k);
      return Functions.BIG_OMEGA.i(k.subtract(2)) == omega && Functions.BIG_OMEGA.i(k.add(2)) == omega;
    });
  }
}
