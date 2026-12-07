package irvine.oeis.a124;

import irvine.oeis.LambdaSequence;

/**
 * A124557 Main diagonal of table A124550.
 * @author Gregory Morse
 */
public class A124557 extends LambdaSequence {

  /** Construct the sequence. */
  public A124557() {
    super(0, new A124550().diagonal(0, 0));
  }
}
