package irvine.oeis.a378;

import irvine.math.function.Functions;
import irvine.math.z.Z;
import irvine.oeis.recur.LeastUnusedMultipleSequence;

/**
 * A378722 a(1) = 1, a(2) = 2. For n &gt; 2, a(n) is the smallest number not already a term which is divisible by A007947(a(n-1)/A020639(a(n-1))).
 * @author Gregory Morse
 */
public class A378722 extends LeastUnusedMultipleSequence {

  /** Construct the sequence. */
  public A378722() {
    super(2);
  }

  @Override
  protected Z select(final Z h, final Z i, final Z j) {
    return multiple(Functions.RAD.z(j.divide(Functions.LPF.z(j))));
  }
}
