package irvine.oeis.a215;



/**
 * A215117 G.f. A(x) satisfies: A(A(A(A(x)))) = G(x) where G(x) = x + 3*x^2 + x*G(G(G(G(x)))) is the g.f. of A215116.
 * @author Gregory Morse
 */
public class A215117 extends A215115 {

  /** Construct the sequence. */
  public A215117() {
    super(4);
  }
}
