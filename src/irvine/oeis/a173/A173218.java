package irvine.oeis.a173;

/**
 * A173218 G.f.: A(x) = Sum_{n&gt;=0} (1 + x)^(n^2+n) / 2^(n+1).
 * @author Gregory Morse
 */
public class A173218 extends A173217 {

  /** Construct the sequence. */
  public A173218() {
    super(j -> j * (j + 1), 1);
  }
}
