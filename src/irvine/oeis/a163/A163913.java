package irvine.oeis.a163;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A163913 Number of integers i in range [A000302(n-1)..A024036(n)] of permutation A163355/A163356 with A163915(i)=i, but not A163355(i)=i.
 * @author Gregory Morse
 */
public class A163913 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A163913() {
    super(new A163914(), v -> v.multiply(3));
  }
}
