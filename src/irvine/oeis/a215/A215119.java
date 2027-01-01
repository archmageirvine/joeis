package irvine.oeis.a215;



/**
 * A215119 G.f. A(x) satisfies: A(A(A(A(A(x))))) = G(x) where G(x) = x + 4*x^2 + x*G(G(G(G(G(x))))) is the g.f. of A215118.
 * @author Gregory Morse
 */
public class A215119 extends A215115 {

  /** Construct the sequence. */
  public A215119() {
    super(5);
  }
}
