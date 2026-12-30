package irvine.oeis.a296;

import irvine.oeis.MultisetComponents;
import irvine.oeis.a059.A059966;

/**
 * A296373 Triangle T(n,k) = number of compositions of n whose factorization into Lyndon words (aperiodic necklaces) is of length k.
 * @author Gregory Morse
 */
public class A296373 extends MultisetComponents {

  /** Construct the sequence. */
  public A296373() {
    super(1, new A059966());
  }
}
