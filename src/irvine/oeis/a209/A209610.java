package irvine.oeis.a209;

import irvine.oeis.array.CityBlockStrip;

/**
 * A209610 T(n,k)=Number of nXk 1..2 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209610 extends CityBlockStrip {

  /** Construct the sequence. */
  public A209610() {
    super(1, 2);
  }
}
