package irvine.oeis.a304;

/**
 * A304186 G.f. A(x) satisfies: 0 = [x^n] (1+x)^((n+1)*(n+2)/2) / A(x) for n&gt;0.
 * @author Gregory Morse
 */
public class A304186 extends A304184 {

  /** Construct the sequence. */
  public A304186() {
    super(n -> n.add(1).multiply(n.add(2)).divide2());
  }
}
