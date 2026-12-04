package irvine.oeis.a124;

/**
 * A124550 Rectangular table, read by antidiagonals, such that the g.f. of row n, R_n(y), satisfies: R_n(y) = [ Sum_{k&gt;=0} y^k * R_{n*k}(y) ]^n for n&gt;=0, with R_0(y)=1.
 * Sum_{k&gt;=0} y^k * R_{n*k}(y) ]^n for n&gt;=0, with R_0(y)=1.
 * @author Gregory Morse
 */
public class A124550 extends RecursiveRowArray {

  /** Construct the sequence. */
  public A124550() {
    super(Mode.PRODUCT_ROW, true);
  }
}
