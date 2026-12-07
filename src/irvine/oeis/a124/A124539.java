package irvine.oeis.a124;

/**
 * A124539 Triangle, read by rows, where row n equals the inverse binomial transform of column n in the rectangular table A124530.
 * table A124530.
 * @author Gregory Morse
 */
public class A124539 extends InverseBinomialColumns {

  /** Construct the sequence. */
  public A124539() {
    super(new A124530(), 0);
  }
}
