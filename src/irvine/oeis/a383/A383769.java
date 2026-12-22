package irvine.oeis.a383;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A383769 Denominators of the sequence whose Dirichlet convolution with itself yields cubes (A000578).
 * @author Gregory Morse
 */
public class A383769 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A383769() {
    super(1, 2, 3, true);
  }
}
