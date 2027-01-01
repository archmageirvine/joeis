package irvine.oeis.a177;



/**
 * A177408 G.f. satisfies: A(x) = x + A( 4*A(x)^4 )^(1/2).
 * @author Gregory Morse
 */
public class A177408 extends A177406 {

  /** Construct the sequence. */
  public A177408() {
    super(2);
  }
}
