package irvine.oeis.a129;

import irvine.oeis.memory.MemorySequence;
import irvine.oeis.triangle.ProductRatioTriangle;

/**
 * A129455 An analog of Pascal's triangle based on A129454. T(n, k) = A129454(n+1)/(A129454(n-k+1)*A129454(k+1)).
 * @author Gregory Morse
 */
public class A129455 extends ProductRatioTriangle {

  /** Construct the sequence. */
  public A129455() {
    super(MemorySequence.cachedSequence(new A129454().skip(1)));
  }
}
