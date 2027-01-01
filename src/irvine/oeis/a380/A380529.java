package irvine.oeis.a380;

import irvine.oeis.a005.A005117;

/**
 * A380529 Smallest prime p such that p^p is a divisor of A380459(A005117(n)), or 1 if no such factor exists, where A380459(n) = Product_{d|n} A276086(n/d)^A349394(d) and A005117 lists the squarefree numbers.
 * @author Gregory Morse
 */
public class A380529 extends A380528 {

  /** Construct the sequence. */
  public A380529() {
    super(new A005117());
  }
}
