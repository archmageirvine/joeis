package irvine.oeis.a304;

/**
 * A304187 G.f. A(x) satisfies: 0 = [x^n] (1+x)^((n+2)*(n+3)/2) / A(x) for n&gt;0.
 * @author Gregory Morse
 */
public class A304187 extends A304184 {

  /** Construct the sequence. */
  public A304187() {
    super(n -> n.add(2).multiply(n.add(3)).divide2());
  }
}
