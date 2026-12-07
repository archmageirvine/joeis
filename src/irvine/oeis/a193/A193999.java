package irvine.oeis.a193;

import irvine.oeis.triangle.GeneratingFunctionTriangle;

/**
 * A193999 Mirror of the triangle A094585.
 * @author Gregory Morse
 */
public class A193999 extends GeneratingFunctionTriangle {

  /** Construct the sequence. */
  public A193999() {
    super(0, "1,1,1", "1,-2,-1,0,2,-1,1,0,2,0,0,-1,0,0,0,0,0,-1,0,0,0");
    setOffset(1);
  }
}
