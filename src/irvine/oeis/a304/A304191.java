package irvine.oeis.a304;

/**
 * A304191 G.f. A(x) satisfies: [x^n] (1+x)^(n^2) / A(x) = 0 for n &gt; 0.
 * @author Gregory Morse
 */
public class A304191 extends A304184 {

  /** Construct the sequence. */
  public A304191() {
    super(n -> n.square());
  }
}
