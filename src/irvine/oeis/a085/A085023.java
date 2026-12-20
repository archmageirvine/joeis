package irvine.oeis.a085;

/**
 * A085023 E.g.f. satisfies exp(x*Sum_{n&gt;=0} floor(a(n)/n!)*x^n) = Sum_{n&gt;=0} a(n)*x^n/n!.
 * @author Sean A. Irvine
 */
public class A085023 extends A085022 {

  /** Construct the sequence. */
  public A085023() {
    super(false, true);
  }
}
