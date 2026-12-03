package irvine.oeis.a125;

import irvine.oeis.LambdaSequence;

/**
 * A125783 Column 3 of table A125781; also, equals column 1 of matrix power A091351^2.
 * @author Gregory Morse
 */
public class A125783 extends LambdaSequence {

  /** Construct the sequence. */
  public A125783() {
    super(0, new A125781().column(3));
  }
}
