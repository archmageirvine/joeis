package irvine.oeis.a376;

import irvine.math.cr.CR;
import irvine.math.z.Z;
import irvine.oeis.LambdaSequence;

/**
 * A376456 Let s(x) be the Maclaurin series for cos(x); then a(n) is the index k for which the (k+1)-st partial sum of s(2*n*Pi) is greatest among all partial sums.
 * @author Gregory Morse
 */
public class A376456 extends LambdaSequence {

  protected A376456(final boolean odd) {
    super(1, n -> {
      // The partial sums of either parity turn when 2k(2k-1) exceeds (2 Pi n)^2.
      final Z k = CR.PI.multiply(n).multiply(4).square().add(CR.ONE).sqrt().floor().add(1).divide(4);
      return k.isOdd() == odd ? k : k.subtract(1);
    });
  }

  /** Construct the sequence. */
  public A376456() {
    this(false);
  }
}
