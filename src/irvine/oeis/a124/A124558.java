package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124558 Secondary diagonal of table A124550; a(n) = A124550(n+1,n).
 * @author Gregory Morse
 */
public class A124558 extends LambdaSequence {

  /** Construct the sequence. */
  public A124558() {
    super(0, new A124550().diagonal(1, 0));
  }
}
