package irvine.oeis.a124;

/**
 * A124469 Triangle, read by rows, where row n equals the inverse binomial transform of column n in the rectangular table A124460.
 * table A124460.
 * @author Gregory Morse
 */
public class A124469 extends InverseBinomialColumns {

  /** Construct the sequence. */
  public A124469() {
    super(new A124460(), 0);
  }
}
