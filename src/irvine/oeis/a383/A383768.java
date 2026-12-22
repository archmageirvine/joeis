package irvine.oeis.a383;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A383768 Numerators of the sequence whose Dirichlet convolution with itself yields cubes (A000578).
 * @author Gregory Morse
 */
public class A383768 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A383768() {
    super(1, 2, 3, false);
  }
}
