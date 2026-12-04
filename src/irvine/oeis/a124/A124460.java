package irvine.oeis.a124;

/**
 * A124460 Rectangular table, read by antidiagonals, such that the o.g.f. of row n, R_n(y), satisfies: R_n(y) = Sum_{k&gt;=0} y^k * R_k(y)^n for n&gt;=0, with R_0(y) = 1/(1-y).
 * Sum_{k&gt;=0} y^k * R_k(y)^n for n&gt;=0, with R_0(y) = 1/(1-y).
 * @author Gregory Morse
 */
public class A124460 extends RecursiveRowArray {

  /** Construct the sequence. */
  public A124460() {
    super(Mode.ROW_POWER, false);
  }
}
