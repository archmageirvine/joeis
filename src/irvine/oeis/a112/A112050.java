package irvine.oeis.a112;

import irvine.oeis.transform.SimpleTransformSequence;

/**
 * A112050 Length of the longest prefix of 1's in the Jacobi-vector {J(2n+1,1),J(2n+1,2),...,J(2n+1,2n)}.
 * @author Gregory Morse
 */
public class A112050 extends SimpleTransformSequence {

  /** Construct the sequence. */
  public A112050() {
    super(1, new A112046(), v -> v.subtract(1));
  }
}
