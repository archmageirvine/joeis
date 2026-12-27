package irvine.oeis.a114;

/**
 * A114832 Each term is previous term plus ceiling of harmonic mean of two previous terms.
 * @author Gregory Morse
 */
public class A114832 extends A114831 {

  /** Construct the sequence. */
  public A114832() {
    super(1, (a, b) -> a.multiply(b).multiply2().subtract(1).divide(a.add(b)).add(1));
  }
}
