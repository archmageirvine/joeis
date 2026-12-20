package irvine.oeis.a085;

/**
 * A085295 E.g.f. satisfies exp(x*Sum_{n&gt;=0} ceiling(a(n)/n!)*x^n) = Sum_{n&gt;=0} a(n)*x^n/n!.
 * @author Sean A. Irvine
 */
public class A085295 extends A085022 {

  /** Construct the sequence. */
  public A085295() {
    super(true, true);
  }
}
