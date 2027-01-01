package irvine.oeis.a127;

import irvine.oeis.triangle.Product;

/**
 * A127253 Product of number triangles A127243 and A127248.
 * @author Gregory Morse
 */
public class A127253 extends Product {

  /** Construct the sequence. */
  public A127253() {
    super(0, new A127243(), new A127248());
  }
}
