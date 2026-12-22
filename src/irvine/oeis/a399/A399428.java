package irvine.oeis.a399;

import irvine.oeis.gf.GfSequence;

/**
 * A399428 The number of chains in "0,1,2" Motzkin trees.
 * @author Gregory Morse
 */
public class A399428 extends GfSequence {

  /** Construct the sequence. */
  public A399428() {
    super(0, "(((((1 - x) - sqrt(((1 - (2*x)) - (3*(x^(2))))))/(2*(x^(2))))*(1/sqrt(((1 - (2*x)) - (3*(x^(2)))))))/(2 - (1/sqrt(((1 - (2*x)) - (3*(x^(2))))))))");
  }
}
