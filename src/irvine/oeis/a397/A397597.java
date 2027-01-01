package irvine.oeis.a397;

import irvine.oeis.a009.A009963;

/**
 * A397597 a(n) = Sum_{k=0..n-1} A009963(n-1,k) * a(k) for n &gt; 0, with a(0) = 1, where A009963(n,k) = F(n)/(F(k)*F(n-k)) and F(n) = Product_{k=0..n} k! is the superfactorial of n (A000178).
 * @author Gregory Morse
 */
public class A397597 extends A397589 {

  /** Construct the sequence. */
  public A397597() {
    super(new A009963());
  }
}
