package irvine.oeis.a230;

import irvine.oeis.FactorialDescent;

/**
 * A230429 Triangle T(n,k) giving the largest member of "the infinite trunk of factorial beanstalk" (A219666) whose factorial base representation contains n digits (A084558) and the most significant such digit (A099563) is k.
 * @author Gregory Morse
 */
public class A230429 extends A230420 {

  /** Construct the sequence. */
  public A230429() {
    super(FactorialDescent.Statistic.MAX, false);
  }
}
