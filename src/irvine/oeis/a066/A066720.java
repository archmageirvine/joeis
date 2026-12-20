package irvine.oeis.a066;

/**
 * A066720 The greedy rational packing sequence: a(1) = 1; for n &gt; 1, a(n) is smallest number such that the ratios a(i)/a(j) for 1 &lt;= i &lt; j &lt;= n are all distinct.
 * @author Sean A. Irvine
 */
public class A066720 extends A066724 {

  /** Construct the sequence. */
  public A066720() {
    // Equal ratios correspond to equal cross-products, including squares.
    super(true);
  }
}
