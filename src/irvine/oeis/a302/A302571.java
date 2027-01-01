package irvine.oeis.a302;

/**
 * A302571 Bi-unitary barely abundant numbers: bi-unitary abundant numbers k such that bsigma(k)/k &lt; bsigma(m)/m for all bi-unitary abundant numbers m &lt; k, where bsigma(k) is the sum of the bi-unitary divisors of k (A188999).
 * @author Gregory Morse
 */
public class A302571 extends A302570 {

  /** Construct the sequence. */
  public A302571() {
    super(Type.BIUNITARY);
  }
}
