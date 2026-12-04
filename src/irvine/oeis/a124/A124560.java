package irvine.oeis.a124;

/**
 * A124560 Rectangular table, read by antidiagonals, such that the g.f. of row n, R_n(y), satisfies: R_n(y) = Sum_{k&gt;=0} y^k * [R_{n*k}(y)]^(n*k) for n&gt;=0, with R_0(y)=1/(1-y).
 * Sum_{k&gt;=0} y^k * [R_{n*k}(y)]^(n*k) for n&gt;=0, with R_0(y)=1/(1-y).
 * @author Gregory Morse
 */
public class A124560 extends RecursiveRowArray {

  /** Construct the sequence. */
  public A124560() {
    super(Mode.PRODUCT_ROW, false);
  }
}
