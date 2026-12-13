package irvine.oeis.a266;

import irvine.oeis.GreedyFibbinaryProduct;

/**
 * A266191 Sequence beginning with a(1)=1, a(2)=2, a(3)=3 and then after each new term a(n) is selected as the least unused number for which a(n)*a(n-1)*a(n-2) is a fibbinary number (A003714), i.e., has no adjacent 1's in its base-2 representation.
 * @author Gregory Morse
 */
public class A266191 extends GreedyFibbinaryProduct {

  /** Construct the sequence. */
  public A266191() {
    super(true, 0, 1, 2, 3);
  }
}
