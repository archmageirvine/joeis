package irvine.oeis.a114;

/**
 * A114834 Each term is previous term plus floor of root mean square of two previous terms.
 * @author Gregory Morse
 */
public class A114834 extends A114831 {

  /** Construct the sequence. */
  public A114834() {
    super(1, (a, b) -> a.square().add(b.square()).divide2().sqrt());
  }
}
