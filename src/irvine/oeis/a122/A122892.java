package irvine.oeis.a122;

import irvine.oeis.LambdaSequence;

/**
 * A122892 Secondary diagonal of triangle A122890.
 * @author Gregory Morse
 */
public class A122892 extends LambdaSequence {

  /** Construct the sequence. */
  public A122892() {
    super(4, new A122890().subdiagonal(2, 4));
  }
}
