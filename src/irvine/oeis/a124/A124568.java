package irvine.oeis.a124;

/**
 * A124568 Triangle, read by rows, where row n equals the inverse binomial transform of the column n in rectangular table A124550 (starting with row 1).
 * table A124550 (starting with row 1).
 * @author Gregory Morse
 */
public class A124568 extends InverseBinomialColumns {

  /** Construct the sequence. */
  public A124568() {
    super(new A124550(), 1);
  }
}
