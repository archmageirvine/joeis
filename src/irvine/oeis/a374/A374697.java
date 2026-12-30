package irvine.oeis.a374;

/**
 * A374697 Number of integer compositions of n whose leaders of strictly increasing runs are weakly decreasing.
 * @author Gregory Morse
 */
public class A374697 extends A374686 {

  /** Construct the sequence. */
  public A374697() {
    super(true, Order.WEAK);
  }
}
