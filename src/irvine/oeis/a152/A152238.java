package irvine.oeis.a152;

/**
 * A152238 A modulo two parity function as a triangle sequence:k=2; t(n,m)=Binomial[n,m]+p(n,m); Always even parity function: p(n,m)=If[Mod[Binomial[n, m], 2] == 0, 2^(k - 1)*Binomial[n, m], If[Mod[Binomial[n, m], 2] == 1 &amp;&amp; Binomial[n, m] &gt; 1, 2^k* Binomial[n, m], 0]].
 * @author Gregory Morse
 */
public class A152238 extends A152237 {

  /** Construct the sequence. */
  public A152238() {
    super(2);
  }
}
