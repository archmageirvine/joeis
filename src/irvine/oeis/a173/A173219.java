package irvine.oeis.a173;

/**
 * A173219 G.f.: A(x) = Sum_{n&gt;=0} (1 + x)^(n(n+1)/2) / 2^(n+1).
 * @author Gregory Morse
 */
public class A173219 extends A173217 {

  /** Construct the sequence. */
  public A173219() {
    super(j -> j * (j + 1) / 2, 1);
  }
}
