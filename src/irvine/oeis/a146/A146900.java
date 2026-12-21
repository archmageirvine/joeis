package irvine.oeis.a146;

/**
 * A146900 Symmetrical polynomial: t0(n,m)=If[Mod[2*Binomial[n, m], 2] - Mod[Binomial[n, m], 2] == 0, Binomial[n, m]/2, Binomial[n, m] + 1]; p(x,n)=If[n == 0, 1, (x + 1)^n + Sum[t0(n,m)*x^m*(1 + x^(n - 2*m)), {m, 1, n - 1}]/2].
 * @author Gregory Morse
 */
public class A146900 extends A146765 {

  /** Construct the sequence. */
  public A146900() {
    super(n -> -1, A146899::weight);
  }
}
