package irvine.oeis.a194;



/**
 * A194044 G.f. satisfies: A(x) = ( Sum_{n&gt;=0} q^(n*(n+1)/2) )^4 where q=x*A(x)^2.
 * @author Gregory Morse
 */
public class A194044 extends A194043 {

  /** Construct the sequence. */
  public A194044() {
    super(2, 4);
  }
}
