package irvine.oeis.a383;

import irvine.oeis.transform.DirichletZetaPower;

/**
 * A383792 Denominators of the sequence whose Dirichlet convolution with itself yields fourth powers (A000583).
 * @author Gregory Morse
 */
public class A383792 extends DirichletZetaPower {

  /** Construct the sequence. */
  public A383792() {
    super(1, 2, 4, true);
  }
}
