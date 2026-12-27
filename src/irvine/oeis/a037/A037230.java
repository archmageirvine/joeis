package irvine.oeis.a037;

/**
 * A037230 Numbers k such that phi(k) &lt; pi(k).
 * @author Georg Fischer
 * @author Gregory Morse
 */
public class A037230 extends A037171 {

  /** Construct the sequence. */
  public A037230() {
    super(1, d -> d < 0);
  }
}
