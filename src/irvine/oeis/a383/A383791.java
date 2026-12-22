package irvine.oeis.a383;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A383791 Numerators of the sequence whose Dirichlet convolution with itself yields fourth powers (A000583).
 * @author Gregory Morse
 */
public class A383791 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A383791() {
    super(1, 2, 4, false);
  }
}
