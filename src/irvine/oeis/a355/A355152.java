package irvine.oeis.a355;

/**
 * A355152 G.f. A(x) satisfies: 0 = Sum_{n=-oo..+oo} x^(n^2) * (x^n - (-1)^n*A(x))^(n+1).
 * @author Gregory Morse
 */
public class A355152 extends A355863 {

  /** Construct the sequence. */
  public A355152() {
    super(true);
  }
}
