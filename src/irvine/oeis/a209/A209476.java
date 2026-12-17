package irvine.oeis.a209;

import irvine.oeis.array.CityBlockStrip;

/**
 * A209476 T(n,k)=Number of nXk 0..2 arrays with every element value z a city block distance of exactly z from another element value z.
 * @author Gregory Morse
 */
public class A209476 extends CityBlockStrip {

  /** Construct the sequence. */
  public A209476() {
    super(0, 2);
  }
}
