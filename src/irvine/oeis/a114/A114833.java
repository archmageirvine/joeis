package irvine.oeis.a114;

/**
 * A114833 Each term is previous term plus ceiling of root mean square of two previous terms.
 * @author Gregory Morse
 */
public class A114833 extends A114831 {

  /** Construct the sequence. */
  public A114833() {
    super(0, (a, b) -> a.square().add(b.square()).subtract(1).divide2().sqrt().add(1));
  }
}
