package irvine.oeis.a124;

/**
 * A124530 Rectangular table, read by antidiagonals, such that the g.f. of row n, R_n(y), satisfies: R_n(y) = Sum_{k&gt;=0} y^k * R_k(y)^(n*k) for n&gt;=0, with R_0(y) = 1/(1-y).
 * Sum_{k&gt;=0} y^k * R_k(y)^(n*k) for n&gt;=0, with R_0(y) = 1/(1-y).
 * @author Gregory Morse
 */
public class A124530 extends RecursiveRowArray {

  /** Construct the sequence. */
  public A124530() {
    super(Mode.PRODUCT_POWER, false);
  }
}
