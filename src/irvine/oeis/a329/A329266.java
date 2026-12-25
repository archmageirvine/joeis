package irvine.oeis.a329;

import irvine.oeis.recur.WeightedSquareRepresentations;

/**
 * A329266 a(n) is the number of solutions of the infinite Diophantine equation Sum_{j&gt;0} j^r*(k_j)^2 = n with k_j integers and r = 4.
 * @author Gregory Morse
 */
public class A329266 extends WeightedSquareRepresentations {

  /** Construct the sequence. */
  public A329266() {
    super(4);
  }
}
