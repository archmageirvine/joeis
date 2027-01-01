package irvine.oeis.a184;



/**
 * A184509 G.f.: A(x) = 1 + x*F(x)*G(x) where F(x) = A(x/F(x)) and G(x) = A(x*G(x)).
 * @author Gregory Morse
 */
public class A184509 extends A184506 {

  /** Construct the sequence. */
  public A184509() {
    super(true);
  }
}
