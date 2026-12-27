package irvine.oeis.a230;

import irvine.oeis.FactorialDescent;

/**
 * A230428 Triangle T(n,k) giving the smallest term in "the infinite trunk of factorial beanstalk" (A219666) whose factorial base representation contains n digits (A084558) and the most significant such digit (A099563) is k.
 * @author Gregory Morse
 */
public class A230428 extends A230420 {

  /** Construct the sequence. */
  public A230428() {
    super(FactorialDescent.Statistic.MIN, false);
  }
}
