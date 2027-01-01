package irvine.oeis.a098;

import irvine.oeis.LambdaSequence;

/**
 * A098040 First occurrence of numbers p such that p = (prime(n)+ prime(n+k))/2 is prime for prime indices n=2, 3, 5... and k=1, 2, ...
 * @author Gregory Morse
 */
public class A098040 extends LambdaSequence {

  /** Construct the sequence. */
  public A098040() {
    super(2, k -> new A098038(k).next());
  }
}
