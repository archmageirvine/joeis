package irvine.oeis.a111;

import irvine.oeis.PartialProductSequence;
import irvine.oeis.a005.A005117;

/**
 * A111059 a(n) = Product_{k=1..n} A005117(k), the product of the first n squarefree positive integers.
 * @author Gregory Morse
 */
public class A111059 extends PartialProductSequence {

  /** Construct the sequence. */
  public A111059() {
    super(1, new A005117());
  }
}
