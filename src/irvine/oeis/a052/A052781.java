package irvine.oeis.a052;


/**
 * A052781 G.f. A(x) satisfies: A(x) = exp( Sum_{k&gt;=1} A(x^k)^5 * x^k / k ).
 * @author Sean A. Irvine
 */
public class A052781 extends A052751 {

  /** Construct the sequence. */
  public A052781() {
    super(5);
  }
}
