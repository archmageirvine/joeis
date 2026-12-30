package irvine.oeis.a296;

import irvine.oeis.LyndonWordParts;

/**
 * A296656 Triangle whose n-th row is the concatenated sequence of all Lyndon compositions of n in reverse-lexicographic order.
 * @author Gregory Morse
 */
public class A296656 extends LyndonWordParts {

  /** Construct the sequence. */
  public A296656() {
    super(false, true);
  }
}
