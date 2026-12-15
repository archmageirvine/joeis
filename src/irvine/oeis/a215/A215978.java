package irvine.oeis.a215;

import irvine.oeis.transform.EulerTransform;

/**
 * A215978 Number of simple unlabeled graphs on n nodes with connected components that are trees or cycles.
 * @author Gregory Morse
 */
public class A215978 extends EulerTransform {

  /** Construct the sequence. */
  public A215978() {
    super(0, new A215981(), 1L);
  }
}
